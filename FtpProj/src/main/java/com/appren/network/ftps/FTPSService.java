package com.appren.network.ftps;

import org.apache.commons.net.ftp.FTPSClient;
import java.io.FileOutputStream;

public class FTPSService {

    /**
     * Downloads a file from an FTPS server (SECURE).
     */
    public void downloadFile() {

        FTPSClient ftps = new FTPSClient();

        try {
            // Connect to FTPS server (explicit FTPS)
            ftps.connect("test.rebex.net", 21);

            // 🔧 REQUIRED behind firewalls
            ftps.enterLocalPassiveMode();

            // Login
            ftps.login("demo", "password");

            // FTPS security setup
            ftps.execPBSZ(0);
            ftps.execPROT("P");

            // Binary mode
            ftps.setFileType(FTPSClient.BINARY_FILE_TYPE);

            // Download file securely
            try (FileOutputStream fos = new FileOutputStream("ftps_readme.txt")) {
                ftps.retrieveFile("readme.txt", fos);
            }

            ftps.logout();
            ftps.disconnect();

            System.out.println("FTPS download completed securely.");

        } catch (Exception e) {
            System.out.println("FTPS failed (likely firewall blocked).");
            e.printStackTrace();
        }
    }
}
