package org.ex.utils;

import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;

import java.io.*;
import java.util.ArrayList;

/**
 * weather-permit -- Bz2FileUtils
 *
 * @author lYJ
 * @create: 2024/4/16
 */

public class Bz2FileUtils {
    /**
     * 构建目录
     *
     * @param outputDir 输出目录
     * @param subDir    子目录
     */
    private static void createDirectory(String outputDir, String subDir) {
        File file = new File(outputDir);
        if (!(subDir == null || subDir.trim().equals(""))) {//子目录不为空
            file = new File(outputDir + File.separator + subDir);
        }
        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            file.mkdirs();
        }
    }

    /**
     * 解压缩bz2文件
     *
     * @param file       压缩包文件
     * @param targetPath 目标文件夹
     * @param delete     解压后是否删除原压缩包文件
     */
    public static String decompressBZ2(File file, String targetPath, boolean delete) {
        FileInputStream fis = null;
        BufferedWriter fos = null;
        BZip2CompressorInputStream bis = null;
        String suffix = ".bz2";
        String targetFilePath =  targetPath + File.separator + file.getName().replace(suffix, ".csv");
        try {
            fis = new FileInputStream(file);
            bis = new BZip2CompressorInputStream(fis);
            // 创建输出目录
            createDirectory(targetPath, null);
//            File tempFile = new File(targetPath + File.separator + file.getName().replace(suffix, ".csv"));
            fos = new BufferedWriter(new FileWriter(targetFilePath));

            ArrayList<Integer> waveData = new ArrayList<>();

            int index = 1 ;
            byte data[] = new byte[1024];
            while ((bis.read(data)) != -1) {
                for (int i = 0; i < data.length ; i = i + 2) {

                    int firstByte = data[i+1] & 0xFF; // 转换为无符号整数
                    int secondByte = data[i] & 0xFF; // 转换为无符号整数

                    int ret = (firstByte << 8) | secondByte;
                    waveData.add(ret);
//                    System.out.println(index ++ +"       "+(short) ret);
                    fos.write(String.valueOf((short) ret));
                    fos.write("\n");
                }
            }

            System.out.println("波形数据长度:"+waveData.size());

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (fis != null) {
                    fis.close();
                }
                if (fos != null) {
                    fos.close();
                }
                if (bis != null) {
                    bis.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return targetFilePath;
    }


}
