package com.svi.tictactoe.config;

import com.svi.tictactoe.constants.ApiPaths;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

/**
 * Enables JAX-RS. Every endpoint is under /api.
 */
@ApplicationPath(ApiPaths.API)
public class TicTacToeApplication extends Application {
}
