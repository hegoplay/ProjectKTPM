const { Eureka } = require('eureka-js-client');
require('dotenv').config();

const PORT = process.env.PORT || 3002;
const HOST_ACCESSIBLE_HOSTNAME = process.env.HOST_ACCESSIBLE_HOSTNAME || 'localhost';
const SERVICE_NAME_INTERNAL = process.env.SERVICE_NAME || 'printer-service';

const client = new Eureka({
  instance: {
    app: SERVICE_NAME_INTERNAL,
    instanceId: `${SERVICE_NAME_INTERNAL}-${PORT}`,
    hostName: SERVICE_NAME_INTERNAL,       // Hostname DÙNG BÊN TRONG Docker network
    ipAddr: SERVICE_NAME_INTERNAL,         // IP (dùng tên host) DÙNG BÊN TRONG Docker network
    statusPageUrl: `http://${HOST_ACCESSIBLE_HOSTNAME}:${PORT}/info`,
    healthCheckUrl: `http://${HOST_ACCESSIBLE_HOSTNAME}:${PORT}/info`,
    homePageUrl: `http://${HOST_ACCESSIBLE_HOSTNAME}:${PORT}/`,
    port: {
      '$': PORT,
      '@enabled': true
    },
    vipAddress: SERVICE_NAME_INTERNAL,
    dataCenterInfo: {
      '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo',
      name: 'MyOwn'
    }
  },
  eureka: {
    host: process.env.EUREKA_HOST || 'eureka-server',
    port: process.env.EUREKA_PORT || 8761,
    servicePath: '/eureka/apps/',
    maxRetries: 10,
    requestRetryDelay: 2000
  }
});

module.exports = client;