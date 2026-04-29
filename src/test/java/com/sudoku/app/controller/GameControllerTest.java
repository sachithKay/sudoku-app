package com.sudoku.app.controller;

import com.sudoku.app.service.MessageService;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

public class GameControllerTest {

    @Test
    public void testRunGameSessionQuitImmediately() {
        MessageService messageService = new MessageService();
        GameController controller = new GameController(messageService);

        ByteArrayInputStream in = new ByteArrayInputStream("quit\n".getBytes());
        Scanner scanner = new Scanner(in);

        boolean result = controller.runGameSession(scanner);
        assertFalse(result, "Game session should return false when user quits.");
    }

    @Test
    public void testRunGameSessionWithSomeCommands() {
        MessageService messageService = new MessageService();
        GameController controller = new GameController(messageService);

        String input = "check\nhint\nquit\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);

        boolean result = controller.runGameSession(scanner);
        assertFalse(result);
    }

    @Test
    public void testRunGameSessionWithInvalidCommand() {
        MessageService messageService = new MessageService();
        GameController controller = new GameController(messageService);

        String input = "invalid_command\nquit\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);

        boolean result = controller.runGameSession(scanner);
        assertFalse(result);
    }

    @Test
    public void testRunGameSessionWithInvalidMove() {
        MessageService messageService = new MessageService();
        GameController controller = new GameController(messageService);

        String input = "Z9 5\nquit\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner scanner = new Scanner(in);

        boolean result = controller.runGameSession(scanner);
        assertFalse(result);
    }
}
