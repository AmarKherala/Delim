package net.amar.delim;

import com.jagrosh.jdautilities.command.CommandClientBuilder;

import io.github.cdimascio.dotenv.Dotenv;
import net.amar.delim.cmd.Erase;
import net.amar.delim.cmd.Execute;
import net.amar.delim.cmd.GetPedos;
import net.amar.delim.cmd.Insert;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.requests.GatewayIntent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.EnumSet;

public class Delim {

    private final Dotenv env = Dotenv.configure()
      .directory("src/main/resources")
      .load();

    private static Connection connection;
    private static JDA jda;
    private static CommandClientBuilder cmd;
    private final String[] prefixes = {"?","&","67","$"};

    public Delim() throws Exception {

      String token = env.get("TOKEN");

      if (token.isBlank()) {
        return; // no message because im lazy
      }

        connection = DriverManager.getConnection("jdbc:sqlite:amaroreo.db");        DBManager.initUsersDB();
        DBManager.initUsersDB();

        cmd = new CommandClientBuilder();
        cmd.setOwnerId(750064880861708421L);
        cmd.setCoOwnerIds(965509239567159336L);
        cmd.setPrefixes(prefixes);
        cmd.setActivity(Activity.watching("Over people :D"));
        cmd.setEmojis("✅", "⚠️", "❌");
        cmd.addCommands(
                new Execute(),
                new Insert(),
                new Erase(),
                new GetPedos()
        );

        jda = JDABuilder.createDefault(token)
                .enableIntents(EnumSet.allOf(GatewayIntent.class))
                .addEventListeners(cmd.build())
                .build();
    }

    public static void main(String[] args) {
        try {
            new Delim();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() {
        return connection;
    }

    public static JDA getJda() {
        return jda;
    }

    public static CommandClientBuilder getCmd() {
        return cmd;
    }

    public String[] getPrefixes() {
        return prefixes;
    }
}
