package com.appren.network.tftp;

import org.apache.commons.net.tftp.TFTP;
import org.apache.commons.net.tftp.TFTPClient;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.net.InetAddress;

public class TFTPService {

    private static final int TFTP_PORT = 69;

    /**
     * Downloads a file from a local TFTP server.
     */
    public void downloadFile(String host, String remoteFile, String localFile) {

        TFTPClient client = new TFTPClient();

        try {
            client.open();
            client.setDefaultTimeout(5000);

            try (FileOutputStream fos = new FileOutputStream(localFile)) {
                client.receiveFile(
                        remoteFile,
                        TFTP.BINARY_MODE,
                        fos,
                        InetAddress.getByName(host),
                        TFTP_PORT
                );
            }

            System.out.println("TFTP download completed.");

        } catch (Exception e) {
            System.out.println("TFTP failed (check base directory).");
            e.printStackTrace();
        } finally {
            client.close();
        }
    }

    /**
     * Uploads a file to a local TFTP server.
     */
    public void uploadFile(String host, String localFile, String remoteFile) {

        TFTPClient client = new TFTPClient();

        try {
            client.open();
            client.setDefaultTimeout(5000);

            try (FileInputStream fis = new FileInputStream(localFile)) {
                client.sendFile(
                        remoteFile,
                        TFTP.BINARY_MODE,
                        fis,
                        InetAddress.getByName(host),
                        TFTP_PORT
                );
            }

            System.out.println("TFTP upload completed.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            client.close();
        }
    }
}
