package org.ex.executor;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.serialization.ClassResolvers;
import io.netty.handler.codec.serialization.ObjectDecoder;
import io.netty.handler.codec.serialization.ObjectEncoder;
import org.ex.handle.CustomByteToMessageHandler;
import org.ex.handle.CustomMessageToByteHandle;
import org.ex.handle.CustomReceiveRawDataHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;


@Service
public class ServerEmbedServer {
    // socket 后台运行 线程
    private Thread thread;
    private Logger logger = LoggerFactory.getLogger(ServerEmbedServer.class);

    @Autowired
    private CustomReceiveRawDataHandler customReceiveRawDataHandler;

    public void start(final int port, final String accessToken, ApplicationContext applicationContext){
        logger.info("socket 服务端监控端口号：" + port);

        thread = new Thread(() -> {
            EventLoopGroup bossGroup = new NioEventLoopGroup();
            EventLoopGroup workerGroup = new NioEventLoopGroup();

            try {
                ServerBootstrap bootstrap = new ServerBootstrap();
                bootstrap.group(bossGroup, workerGroup)
                        .channel(NioServerSocketChannel.class)
                        .option(ChannelOption.SO_BACKLOG, 1024)
                        .childHandler(new ChannelInitializer<SocketChannel>() {
                            @Override
                            public void initChannel(SocketChannel channel) {
                                channel.pipeline()
                                        .addLast(new CustomByteToMessageHandler())
                                        .addLast(customReceiveRawDataHandler)
//                                        .addLast(idleStateServerHandler)
                                        .addLast(new CustomMessageToByteHandle())
                                ;
                            }
                        })
                        .childOption(ChannelOption.SO_KEEPALIVE, Boolean.TRUE);
                ChannelFuture future = bootstrap.bind(port).sync();
                future.channel().closeFuture().sync();

            } catch (InterruptedException e) {
                logger.error("ServerEmbedServer 异常：", e);
            } catch (Exception e) {
                logger.error("ServerEmbedServer E 异常：", e);
            } finally {
                try {
                    workerGroup.shutdownGracefully();
                    bossGroup.shutdownGracefully();
                } catch (Exception e) {
                    logger.error("EmbedServer 发生异常：", e);
                }
            }

        });
        // daemon, service jvm, user thread leave >>> daemon leave >>> jvm leave
        thread.setDaemon(true);
        thread.start();

    }



    public void stop() {
    }

}
