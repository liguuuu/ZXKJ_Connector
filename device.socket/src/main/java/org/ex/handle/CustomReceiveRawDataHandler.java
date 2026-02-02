package org.ex.handle;


import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import org.ex.services.ReceiveDataService;
import org.ex.utils.DateUtils;
import org.ex.utils.ToolUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.InetSocketAddress;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Service
@ChannelHandler.Sharable
public class CustomReceiveRawDataHandler extends ChannelInboundHandlerAdapter {
    Logger logger = LoggerFactory.getLogger(CustomReceiveRawDataHandler.class);

    // 线程池 用于处理 客户端数据入库
    private static final ExecutorService CustomReceiveThreadPool
            = new ThreadPoolExecutor(7, 10, 20,
            TimeUnit.MINUTES, new ArrayBlockingQueue<>(1000),
            (r) -> new Thread(r, "Custom-Receive-Thread"),
            new ThreadPoolExecutor.DiscardPolicy());


    @Autowired
    private ReceiveDataService receiveDataService;



    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg){

        String rawDataStr = msg.toString();

        String header = rawDataStr.substring(0,4);
        String ender = rawDataStr.substring(rawDataStr.length() - 4,rawDataStr.length());

        if("434E".equalsIgnoreCase(header) && "0D0A".equalsIgnoreCase(ender) && rawDataStr.length()>=134){
            CustomReceiveThreadPool.execute(receiveDataService.receiveData(rawDataStr,ctx));
        }


    }

    // 异常处理类
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        logger.error(cause.getMessage());
        ctx.close();
    }

    /**
     * 读取完毕客户端 发送过来的 数据操作
     *
     * @param ctx
     * @throws Exception
     */
    @Override
    public void channelReadComplete(ChannelHandlerContext ctx) {
        System.out.println("服务端接收数据完毕..");
    }



    @Override
    public void handlerAdded(ChannelHandlerContext ctx) {
        Channel channel = ctx.channel();
        System.out.println("新增连接：" + channel.remoteAddress().toString());

    }

    @Override
    public void handlerRemoved(ChannelHandlerContext ctx) {
        Channel channel = ctx.channel();
        System.out.println("断开连接：" + channel.remoteAddress().toString());
    }
}
