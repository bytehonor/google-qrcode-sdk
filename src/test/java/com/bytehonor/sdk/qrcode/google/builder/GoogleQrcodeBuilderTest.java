package com.bytehonor.sdk.qrcode.google.builder;


import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.qrcode.google.model.QrcodeRequest;

public class GoogleQrcodeBuilderTest {

    @Test
    public void testBuildWithLogo() {
        String destPath = "D:/data/testBuildWithLogo.png";
        String logoPath = "D:/data/wechatpay_logo_150.jpg";
        QrcodeRequest reuqest = QrcodeRequest.make("hello world", destPath, logoPath);
        GoogleQrcodeBuilder.build(reuqest);

        File file = new File(destPath);
        assertTrue(file.exists(), "testBuildWithLogo");
    }

    @Test
    public void testBuild() {
        String destPath = "D:/data/testBuild.png";
        QrcodeRequest reuqest = QrcodeRequest.make("hello world", destPath);
        GoogleQrcodeBuilder.build(reuqest);

        File file = new File(destPath);
        assertTrue(file.exists(), "testBuild");
    }

}
