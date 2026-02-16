package com.appren.network.ftp;

import org.apache.commons.net.ftp.FTPClient;
import java.io.FileOutputStream;

public class FTPService {

    /**
     * Downloads a file from an FTP server (INSECURE).
     */
    public void downloadFile() {

        FTPClient ftp = new FTPClient();

        try {
            // Connect to public FTP test server
            ftp.connect("test.rebex.net");

            // 🔧 REQUIRED behind firewalls
            ftp.enterLocalPassiveMode();

            // Login
            ftp.login("demo", "password");

            // Use binary mode
            ftp.setFileType(FTPClient.BINARY_FILE_TYPE);

            // Download file
            try (FileOutputStream fos = new FileOutputStream("ftp_readme.txt")) {
                ftp.retrieveFile("readme.txt", fos);
            }

            ftp.logout();
            ftp.disconnect();

            System.out.println("FTP download completed successfully.");

        } catch (Exception e) {
            System.out.println("FTP failed (likely firewall blocked).");
            e.printStackTrace();
        }
    }
}

//so on