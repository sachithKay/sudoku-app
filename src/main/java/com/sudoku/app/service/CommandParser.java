package com.sudoku.app.service;

/**
 * Parses user input into commands.
 */
public class CommandParser {

    private final MessageService messageService;

    public CommandParser(MessageService msg) {
        this.messageService = msg;
    }

    public static class Command {
        public enum Type {
            MOVE, CLEAR, HINT, CHECK, QUIT, INVALID
        }

        public Type type;
        public int row = -1;
        public int col = -1;
        public int value = -1;
        public String error;

        public Command(Type type) {
            this.type = type;
        }
    }

    public Command parse(String input) {
        if (input == null || input.trim().isEmpty()) {
            return new Command(Command.Type.INVALID);
        }

        String[] parts = input.trim().split("\\s+");
        String first = parts[0].toLowerCase();

        if (first.equals("quit"))
            return new Command(Command.Type.QUIT);
        if (first.equals("hint"))
            return new Command(Command.Type.HINT);
        if (first.equals("check"))
            return new Command(Command.Type.CHECK);

        if (parts.length >= 2) {
            String coord = parts[0].toUpperCase();
            if (coord.length() != 2)
                return invalid(messageService.getMessage("error.coordinate_format"));

            char rowChar = coord.charAt(0);
            char colChar = coord.charAt(1);

            // convert char to int cordinates
            int row = rowChar - 'A';
            int col = colChar - '1';

            if (row < 0 || row >= 9 || col < 0 || col >= 9) {
                return invalid(messageService.getMessage("error.coordinate_range"));
            }

            if (parts[1].equalsIgnoreCase("clear")) {
                Command cmd = new Command(Command.Type.CLEAR);
                cmd.row = row;
                cmd.col = col;
                return cmd;
            }

            try {
                int val = Integer.parseInt(parts[1]);
                if (val < 1 || val > 9) {
                    return invalid(messageService.getMessage("error.invalid_value"));
                }
                Command cmd = new Command(Command.Type.MOVE);
                cmd.row = row;
                cmd.col = col;
                cmd.value = val;
                return cmd;
            } catch (NumberFormatException e) {
                return invalid(messageService.getMessage("error.invalid_input"));
            }
        }

        return invalid(messageService.getMessage("error.unknown_command"));
    }

    private Command invalid(String error) {
        Command cmd = new Command(Command.Type.INVALID);
        cmd.error = error;
        return cmd;
    }
}
