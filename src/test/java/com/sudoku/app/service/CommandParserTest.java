package com.sudoku.app.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommandParserTest {
    private final MessageService messageService = new MessageService();
    private final CommandParser parser = new CommandParser(messageService);

    @Test
    public void testMoveCommand() {
        CommandParser.Command cmd = parser.parse("A3 4");
        assertEquals(CommandParser.Command.Type.MOVE, cmd.type);
        assertEquals(0, cmd.row);
        assertEquals(2, cmd.col);
        assertEquals(4, cmd.value);
    }

    @Test
    public void testClearCommand() {
        CommandParser.Command cmd = parser.parse("C5 clear");
        assertEquals(CommandParser.Command.Type.CLEAR, cmd.type);
        assertEquals(2, cmd.row);
        assertEquals(4, cmd.col);
    }

    @Test
    public void testHintCommand() {
        CommandParser.Command cmd = parser.parse("hint");
        assertEquals(CommandParser.Command.Type.HINT, cmd.type);
    }

    @Test
    public void testCheckCommand() {
        CommandParser.Command cmd = parser.parse("check");
        assertEquals(CommandParser.Command.Type.CHECK, cmd.type);
    }

    @Test
    public void testQuitCommand() {
        CommandParser.Command cmd = parser.parse("quit");
        assertEquals(CommandParser.Command.Type.QUIT, cmd.type);
    }

    @Test
    public void testInvalidCommands() {
        assertEquals(messageService.getMessage("error.coordinate_range"), parser.parse("Z1 5").error);
        assertEquals(messageService.getMessage("error.coordinate_format"), parser.parse("A10 5").error);
        assertEquals(messageService.getMessage("error.invalid_value"), parser.parse("A1 0").error);
        assertEquals(messageService.getMessage("error.invalid_value"), parser.parse("A1 10").error);
        assertEquals(messageService.getMessage("error.unknown_command"), parser.parse("maybe").error);
    }
}
