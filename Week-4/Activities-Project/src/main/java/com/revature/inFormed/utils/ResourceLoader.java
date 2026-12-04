package com.revature.inFormed.utils;

import java.net.URL;

public class ResourceLoader {
    public static URL getResource(String path) {
        return ResourceLoader.class.getClassLoader().getResource(path);
    }
}
