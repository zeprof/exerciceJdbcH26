package com.cal;

public class Main {
    public static void main(String[] args) throws Exception {
        TcpServer.startTcpServer();
        JDBCclass.createDatabase();
        JDBCclass.insertRecords();
        JDBCclass.selectRecords();
//        JDBCclass.updateRecord();
//        JDBCclass.deleteRecord();
//        JDBCclass.whereClause();
//        JDBCclass.prepareStatement();

        //Thread.currentThread().join();
    }
}