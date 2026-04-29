package com.sudoku.app;

import com.sudoku.app.controller.GameController;
import com.sudoku.app.service.MessageService;
import java.util.Scanner;

/**
 * Main entry point for the Sudoku CLI game.
 * Responsible for application bootstrap and top-level session management.
 */
public class App {

    public static void main(String[] args) {
        MessageService messageService = new MessageService();
        System.out.println(messageService.getMessage("game.welcome"));

        GameController controller = new GameController(messageService);

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                if (!controller.runGameSession(scanner)) {
                    break;
                }

                System.out.println("\n" + messageService.getMessage("game.play.again"));
                String input = scanner.nextLine().trim();
                if (input.equalsIgnoreCase("quit"))
                    break;
            }
        }
    }
}
