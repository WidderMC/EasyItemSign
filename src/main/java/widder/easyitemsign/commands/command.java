package widder.easyitemsign.commands;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;

public class command {

    public static void RegisterCommand() {
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, selection) -> {
            dispatcher.register(Commands.literal("sign")
                    .then(Commands.argument("text", StringArgument.greedyString())
                            .executes(context -> {
                                return Sign.sign(context.getSource(), StringArgument.getString(context, "text"), false);
                            }))
                    .then(Commands.literal("add")
                        .then(Commands.argument("text", StringArgument.greedyString())
                            .executes(context -> {
                                return Sign.sign(context.getSource(), StringArgument.getString(context, "text"), true);
                            }))));
        });
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, selection) -> {
            dispatcher.register(Commands.literal("unsign")
                    .executes(context -> {
                        return UnSign.unsign(context.getSource());
                    }));
        });
    }
}