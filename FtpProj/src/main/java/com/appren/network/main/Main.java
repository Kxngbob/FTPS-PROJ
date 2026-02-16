package com.appren.network.main;

import com.appren.network.ftp.FTPService;
import com.appren.network.ftps.FTPSService;
import com.appren.network.tftp.TFTPService;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== FTP TEST ===");
        new FTPService().downloadFile();

        System.out.println("\n=== FTPS TEST ===");
        new FTPSService().downloadFile();

        System.out.println("\n=== TFTP TEST ===");
        new TFTPService().downloadFile(
                "127.0.0.1",
                "readme.txt",
                "tftp_readme.txt"
        );
    }
}
//
