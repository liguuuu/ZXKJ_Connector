package org.ex.handle;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import org.ex.utils.ToolUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;

public class CustomMessageToByteHandle  extends MessageToByteEncoder<String> {
    Logger logger = LoggerFactory.getLogger(CustomMessageToByteHandle.class);
    @Override
    protected void encode(ChannelHandlerContext channelHandlerContext, String s, ByteBuf byteBuf) {
        byteBuf.writeBytes(ToolUntil.hexString2Bytes(s));
    }
}
