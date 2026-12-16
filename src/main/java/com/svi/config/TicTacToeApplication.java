package com.svi.config;

import com.svi.constant.ApiPaths;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath(ApiPaths.API_V1)
public class TicTacToeApplication extends Application {
}
