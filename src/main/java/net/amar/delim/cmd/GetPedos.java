package net.amar.delim.cmd;

import com.jagrosh.jdautilities.command.Command;
import com.jagrosh.jdautilities.command.CommandEvent;
import net.amar.delim.DBManager;
import net.dv8tion.jda.api.entities.User;

import java.sql.SQLException;
import java.util.List;

public class GetPedos extends Command {

    public GetPedos() {
        this.name = "blacklist";
        this.help = "get the blacklist from the list";
    }

    @Override
    protected void execute(CommandEvent event) {
        try {
            List<String> users = DBManager.getUsers();
            StringBuilder bs = new StringBuilder();

            for (String l : users) {
                User u = event.getJDA().retrieveUserById(l).complete();
                bs.append(u.getName()).append("\n");
            }

            if (bs.isEmpty()) {
              event.replyError("There are no people in the list");
              return;
            }

            event.replySuccess("```\n%s```".formatted(bs));
        } catch (SQLException e) {
            event.replyError("Something went wrong\n[%s]".formatted(e.getMessage()));
        }

    }
}
