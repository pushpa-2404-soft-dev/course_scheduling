package com.course_scheduling.backend.utility;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import com.course_scheduling.backend.commands.ICommand;
import com.course_scheduling.backend.constants.Constants;

/**
 * CommandInvoker is responsible for: - Registering commands - Parsing input commands - Executing
 * the corresponding command implementation
 */
public class CommandInvoker {

  private final Map<String, ICommand> commands = new HashMap<>();

  /**
   * Registers a command with its command name.
   *
   * @param commandName command keyword
   * @param command command implementation
   */
  public void register(String commandName, ICommand command) {
    commands.putIfAbsent(commandName, command);
  }

  /**
   * Returns command implementation based on command name.
   *
   * @param commandName name of command
   * @return ICommand implementation
   */
  public ICommand get(String commandName) {
    return commands.get(commandName);
  }

  /**
   * Parses input command into tokens.
   *
   * @param input command line string
   * @return list of tokens
   */
  private List<String> parse(String input) {
    if (input == null || input.trim().isEmpty()) {
      return Collections.emptyList();
    }
    return Arrays.asList(input.trim().split("\\s+"));
  }

  /**
   * Executes the appropriate command based on input.
   *
   * @param input raw command string
   */
  public void invoke(String input) {
    List<String> tokens = parse(input);
    if (tokens.isEmpty()) {
      System.out.println(Constants.INPUT_DATA_ERROR);
      return;
    }
    ICommand command = get(tokens.get(0));
    if (Objects.isNull(command)) {
      System.out.println(Constants.INPUT_DATA_ERROR);
      return;
    }
    command.invoke(tokens);
  }
}

