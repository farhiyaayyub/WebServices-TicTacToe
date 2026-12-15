package com.svi.tictactoe.config;

import com.svi.tictactoe.constants.ApiPaths;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath(ApiPaths.REST)
public class TicTacToeApplication extends Application {
}
