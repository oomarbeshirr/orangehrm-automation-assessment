package com.hcm.orange.utils;

import java.util.Properties;

public class ConfigUtils {

    private  Properties properties;
    private static ConfigUtils configUtils;


    private ConfigUtils(){
        String env = System.getProperty("env", "PRODUCTION");

        switch (env) {

            case "PRODUCTION":
                properties = PropertiesUtils.loadProperties(
                        "src/test/java/com/hcm/orange/config/production.properties"
                );
                break;

            case "Staging":
                properties = PropertiesUtils.loadProperties(
                        "src/test/java/com/hcm/orange/config/staging.properties"
                );
                break;

            default:
                throw new RuntimeException("Environment is not supported");
        }

    }

    public static ConfigUtils getInstance(){
        if(configUtils == null){
            configUtils = new ConfigUtils();
        }
        return configUtils;
    }

    public  String getBaseUrl(){
        String baseUrl =  properties.getProperty("baseUrl");
        if(baseUrl != null) return baseUrl;
        throw new RuntimeException("Could not find the baseURL in the properity file");


    }

    public  String getuserName(){
        String userName =  properties.getProperty("userName");
        if(userName != null) return userName;
        throw new RuntimeException("Could not find the userName in the property file");


    }

    public  String getPassword(){
        String password =  properties.getProperty("password");
        if(password != null) return password;
        throw new RuntimeException("Could not find the password in the property file");


    }
}
