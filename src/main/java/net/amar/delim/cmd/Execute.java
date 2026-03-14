package net.amar.delim.cmd;

import com.jagrosh.jdautilities.command.Command;
import com.jagrosh.jdautilities.command.CommandEvent;
import net.amar.delim.DBManager;
import net.amar.delim.Delim;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;

import java.awt.Color;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Execute extends Command {

    public Execute() {
        this.name = "execute";
        this.help = "execute them bad people";
        this.ownerCommand = true;
        this.botPermissions = new Permission[] {
                Permission.BAN_MEMBERS
        };
    }
    @Override
    protected void execute(CommandEvent event) {
        try {

            List<String> users = DBManager.getUsers();
            TextChannel ch = event.getTextChannel();

            for (Guild g : Delim.getJda().getGuilds()) {

                for (String id : users) {
                    event.getJDA().retrieveUserById(id).queue(
                            user -> {
                                g.ban(user, 0, TimeUnit.DAYS).queue(
                                        success -> ch.sendMessageEmbeds(banned(g, user).build()).queue(),
                                        failure -> ch.sendMessage("Failed to ban %s\n[%s]".formatted(user.getName(), failure.getMessage())).queue()
                                );
                            }, fail -> ch.sendMessage("Failed to get user").queue()
                    );
                }

            }

            event.replySuccess("Command executed successfully");
        } catch (SQLException e) {
            event.replyError("Failed to execute command\n[%s]".formatted(e.getMessage()));
        }
    }

    private EmbedBuilder banned(Guild guild, User user) {
      return new EmbedBuilder()
        .setTitle("Banned %s".formatted(user.getName()))
        .setDescription("Banned **%s**".formatted(user.getName()))
        .setTimestamp(OffsetDateTime.now())
        .setColor(Color.GREEN)
        .setFooter("Guild: %s".formatted(guild.getName()), guild.getIcon().getUrl());
    }
}
