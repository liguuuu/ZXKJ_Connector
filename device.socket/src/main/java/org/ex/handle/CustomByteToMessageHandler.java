package org.ex.handle;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import org.ex.utils.ToolUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class CustomByteToMessageHandler  extends ByteToMessageDecoder {
    Logger logger = LoggerFactory.getLogger(CustomByteToMessageHandler.class);

    @Override
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {

        byte[] tempByte = new byte[byteBuf.readableBytes()];
        byteBuf.readBytes(tempByte);
//        String tempStr = new String(tempByte);
        list.add(ToolUntil.bytesToHexString(tempByte));
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause)  {
        logger.error(cause.getMessage());
    }
}
