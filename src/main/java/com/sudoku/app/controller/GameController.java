package com.sudoku.app.controller;

import com.sudoku.app.service.CommandParser;
import com.sudoku.app.service.GameService;
import com.sudoku.app.service.MessageService;
import com.sudoku.app.service.SudokuGenerator;
import com.sudoku.app.service.SudokuValidator;
import com.sudoku.app.view.BoardRenderer;
import java.util.List;
import java.util.Scanner;

/**
 * Orchestrates the game flow and user interactions.
 */
public class GameController {
    private static final int PRE_FILLED_COUNT = 30;
    private final BoardRenderer renderer;
    private final CommandParser parser;
    private final MessageService messageService;

    public GameController(MessageService msg) {
        this.messageService = msg;
        this.renderer = new BoardRenderer();
        this.parser = new CommandParser(msg);
    }

    /**
     * Executes the game loop.
     */
    public boolean runGameSession(Scanner scanner) {
        SudokuValidator validator = new SudokuValidator(messageService);
        SudokuGenerator generator = new SudokuGenerator();
        GameService game = new GameService(generator, validator, messageService, PRE_FILLED_COUNT);

        System.out.println("\n" + messageService.getMessage("game.puzzle.header"));
        renderer.render(game.getBoard());

        while (true) {
            System.out.println("\n" + messageService.getMessage("game.command.prompt"));
            String input = scanner.nextLine();
            CommandParser.Command cmd = parser.parse(input);

            if (cmd.type == CommandParser.Command.Type.QUIT) {
                System.out.println(messageService.getMessage("game.quit"));
                return false;
            }

            processCommand(cmd, game);

            if (game.isGameOver()) {
                System.out.println("\n" + messageService.getMessage("game.grid.current"));
                renderer.render(game.getBoard());
                System.out.println("\n" + messageService.getMessage("game.success"));
                return true;
            }

            System.out.println("\n" + messageService.getMessage("game.grid.current"));
            renderer.render(game.getBoard());
        }
    }

    private void processCommand(CommandParser.Command cmd, GameService game) {
        switch (cmd.type) {
            case MOVE:
                System.out.println("\n" + game.handleMove(cmd.row, cmd.col, cmd.value));
                break;
            case CLEAR:
                System.out.println("\n" + game.handleClear(cmd.row, cmd.col));
                break;
            case HINT:
                System.out.println("\n" + game.getHint());
                break;
            case CHECK:
                List<String> violations = game.checkValidity();
                if (violations.isEmpty()) {
                    System.out.println("\n" + messageService.getMessage("violation.none"));
                } else {
                    System.out.println();
                    violations.forEach(System.out::println);
                }
                break;
            default:
                System.out.println(
                        "\n" + (cmd.error != null ? cmd.error : messageService.getMessage("error.unknown_command")));
                break;
        }
    }
}
