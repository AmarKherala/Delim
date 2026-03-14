package net.amar.delim.cmd;

import com.jagrosh.jdautilities.command.Command;
import com.jagrosh.jdautilities.command.CommandEvent;
import net.amar.delim.DBManager;

public class Erase extends Command {

    public Erase() {
        this.name = "erase";
        this.help = "erase from bad users db";
        this.ownerCommand = true;
        this.arguments = "[id]";
        this.aliases = new String[]{"r","unpedo"};
    }

    @Override
    protected void execute(CommandEvent event) {
        try {
            event.getJDA().retrieveUserById(event.getArgs())
                    .queue(
                            s -> {
                                try {
                                   if (DBManager.deleteUser(event.getArgs())) event.replySuccess("Deleted %s from the files".formatted(s.getName()));
                                } catch (Exception e) {
                                    event.replyError("Something went wrong\n[%s]".formatted(e.getMessage()));
                                }
                            }, f -> event.replyError("Something went wrong\n[%s]".formatted(f.getMessage()))
                    );
        } catch (NumberFormatException e) {
            event.replyError("Invalid ID");
        }
    }
}
