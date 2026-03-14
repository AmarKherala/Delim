package net.amar.delim.cmd;

import com.jagrosh.jdautilities.command.Command;
import com.jagrosh.jdautilities.command.CommandEvent;
import net.amar.delim.DBManager;

import java.sql.SQLException;

public class Insert extends Command {

    public Insert() {
        this.name = "insert";
        this.help = "insert into bad users db";
        this.ownerCommand = true;
        this.arguments = "[id]";
        this.aliases = new String[]{"add","pedo"};
    }

    @Override
    protected void execute(CommandEvent event) {
        String args = event.getArgs();
        try {
            event.getJDA().retrieveUserById(args).queue(
                    s -> {
                        try {
                            DBManager.insertIntoUsers(s.getId());
                            event.replySuccess("Added %s into the files :)".formatted(s.getName()));
                        } catch (SQLException e) {
                            event.replyError("Something went wrong\n[%s]".formatted(e.getMessage()));
                        }
                    }, e -> event.replyError("User not found\n[%s]".formatted(e.getMessage()))
            );
        } catch (NumberFormatException e) {
            event.replyError("Invalid ID");
        } catch (Exception e) {
            event.replyError("Something went wrong\n[%s]".formatted(e.getMessage()));
        }
    }
}
