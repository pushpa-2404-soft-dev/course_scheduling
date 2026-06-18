package com.course_scheduling.backend.commands;

import java.util.List;

/**
 * ICommand defines a contract for all command implementations.
 * 
 * Each command must implement the invoke method which executes the command logic using the parsed
 * tokens from the input.
 */
public interface ICommand {
    /**
     * Executes the command logic.
     *
     * @param tokens list of tokens parsed from input command
     */
    void invoke(List<String> tokens);
}
