/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.ocep;

/**
 *
 * @author htc
 */
public class Configuration {
    private String name;
    private long executionBlockCount; //2000,
    private long corePoolSize; //100,
    private long maximumPoolSize; //200,
    private long keepAliveTime; //200,
    private long threadSleep;// 1000,
    private long connectionsPerHostLocalMin;// 4,
    private long connectionsPerHostLocalMax;// 4,
    private long connectionsPerHostRemoteMin;// 2,
    private long connectionsPerHostRemoteMax;// 4,
    private long maxRequestsPerConnectionLocal;// 32768,
    private long maxRequestsPerConnectionRemote;// 2000,
    private String[] hostnames;// ["192.168.140.160","192.168.140.161", "192.168.140.162"],
    private String username;// "PD9vHpThdZ4abNwF+S+MUw==",
    private String password;// "u3LwDMVYfnjFGwqHzr4ZdA==",
    private long port;// 9042,
    private String[] keyspaces;// ["ms"],
    private String policyLocalDc;// "dc1",
    private long policyUsedHostsPerRemoteDc;// 2

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getExecutionBlockCount() {
        return executionBlockCount;
    }

    public void setExecutionBlockCount(long executionBlockCount) {
        this.executionBlockCount = executionBlockCount;
    }

    public long getCorePoolSize() {
        return corePoolSize;
    }

    public void setCorePoolSize(long corePoolSize) {
        this.corePoolSize = corePoolSize;
    }

    public long getMaximumPoolSize() {
        return maximumPoolSize;
    }

    public void setMaximumPoolSize(long maximumPoolSize) {
        this.maximumPoolSize = maximumPoolSize;
    }

    public long getKeepAliveTime() {
        return keepAliveTime;
    }

    public void setKeepAliveTime(long keepAliveTime) {
        this.keepAliveTime = keepAliveTime;
    }

    public long getThreadSleep() {
        return threadSleep;
    }

    public void setThreadSleep(long threadSleep) {
        this.threadSleep = threadSleep;
    }

    public long getConnectionsPerHostLocalMin() {
        return connectionsPerHostLocalMin;
    }

    public void setConnectionsPerHostLocalMin(long connectionsPerHostLocalMin) {
        this.connectionsPerHostLocalMin = connectionsPerHostLocalMin;
    }

    public long getConnectionsPerHostLocalMax() {
        return connectionsPerHostLocalMax;
    }

    public void setConnectionsPerHostLocalMax(long connectionsPerHostLocalMax) {
        this.connectionsPerHostLocalMax = connectionsPerHostLocalMax;
    }

    public long getConnectionsPerHostRemoteMin() {
        return connectionsPerHostRemoteMin;
    }

    public void setConnectionsPerHostRemoteMin(long connectionsPerHostRemoteMin) {
        this.connectionsPerHostRemoteMin = connectionsPerHostRemoteMin;
    }

    public long getConnectionsPerHostRemoteMax() {
        return connectionsPerHostRemoteMax;
    }

    public void setConnectionsPerHostRemoteMax(long connectionsPerHostRemoteMax) {
        this.connectionsPerHostRemoteMax = connectionsPerHostRemoteMax;
    }

    public long getMaxRequestsPerConnectionLocal() {
        return maxRequestsPerConnectionLocal;
    }

    public void setMaxRequestsPerConnectionLocal(long maxRequestsPerConnectionLocal) {
        this.maxRequestsPerConnectionLocal = maxRequestsPerConnectionLocal;
    }

    public long getMaxRequestsPerConnectionRemote() {
        return maxRequestsPerConnectionRemote;
    }

    public void setMaxRequestsPerConnectionRemote(long maxRequestsPerConnectionRemote) {
        this.maxRequestsPerConnectionRemote = maxRequestsPerConnectionRemote;
    }

    public String[] getHostnames() {
        return hostnames;
    }

    public void setHostnames(String[] hostnames) {
        this.hostnames = hostnames;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getPort() {
        return port;
    }

    public void setPort(long port) {
        this.port = port;
    }

    public String[] getKeyspaces() {
        return keyspaces;
    }

    public void setKeyspaces(String[] keyspaces) {
        this.keyspaces = keyspaces;
    }

    public String getPolicyLocalDc() {
        return policyLocalDc;
    }

    public void setPolicyLocalDc(String policyLocalDc) {
        this.policyLocalDc = policyLocalDc;
    }

    public long getPolicyUsedHostsPerRemoteDc() {
        return policyUsedHostsPerRemoteDc;
    }

    public void setPolicyUsedHostsPerRemoteDc(long policyUsedHostsPerRemoteDc) {
        this.policyUsedHostsPerRemoteDc = policyUsedHostsPerRemoteDc;
    }
    
    void setear(){
        this.setExecutionBlockCount(2000); 
        this.setCorePoolSize(100);
        this.setMaximumPoolSize(200);
        this.setKeepAliveTime(200); 
        this.setThreadSleep(1000);
        this.setConnectionsPerHostLocalMin(4);
        this.setConnectionsPerHostLocalMax(4);
        this.setConnectionsPerHostRemoteMin(2);
        this.setConnectionsPerHostRemoteMax(4);
        this.setMaxRequestsPerConnectionLocal(32768);
        this.setMaxRequestsPerConnectionRemote(2000);
        this.setUsername("PD9vHpThdZ4abNwF+S+MUw==");
        this.setPassword("u3LwDMVYfnjFGwqHzr4ZdA==");
        this.setPort(9042);
        this.setPolicyLocalDc("dc1");
        this.setPolicyUsedHostsPerRemoteDc(2);
    }
    
    
    
}
