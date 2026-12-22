package mchorse.mappet.client.gui.npc;

import mchorse.mappet.api.npcs.NpcState;
import mchorse.mappet.client.gui.utils.GuiBlockPosAndTriggerList;
import mchorse.mappet.client.gui.utils.GuiBlockPosElement;
import mchorse.mappet.client.gui.utils.GuiBlockPosList;
import mchorse.mclib.client.gui.framework.elements.GuiElement;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiIconElement;
import mchorse.mclib.client.gui.framework.elements.buttons.GuiToggleElement;
import mchorse.mclib.client.gui.framework.elements.input.GuiTextElement;
import mchorse.mclib.client.gui.framework.elements.input.GuiTrackpadElement;
import mchorse.mclib.client.gui.framework.elements.utils.GuiLabel;
import mchorse.mclib.client.gui.utils.Elements;
import mchorse.mclib.client.gui.utils.Icons;
import mchorse.mclib.client.gui.utils.keys.IKey;
import net.minecraft.client.Minecraft;

public class GuiNpcMovementPanel extends GuiNpcPanel
{
    private final GuiTrackpadElement pathDistance;
    private final GuiTrackpadElement fallback;
    public GuiTrackpadElement speed;
    public GuiTrackpadElement flightMaxHeight;
    public GuiTrackpadElement flightMinHeight;
    public GuiTrackpadElement jumpPower;
    public GuiBlockPosList steeringOffset;
    public GuiToggleElement hasPost;
    public GuiBlockPosElement postPosition;
    public GuiTrackpadElement postRadius;
    public GuiToggleElement patrolCirculate;
    public GuiBlockPosAndTriggerList patrol;
    public GuiTextElement follow;

    public GuiNpcMovementPanel(Minecraft mc)
    {
        super(mc);

        this.pathDistance = new GuiTrackpadElement(mc, (v) -> this.state.pathDistance.set(v.floatValue()));
        this.fallback = new GuiTrackpadElement(mc, (v) -> this.state.fallback.set(v.floatValue()));
        this.fallback.limit(0, 64);
        this.speed = new GuiTrackpadElement(mc, (v) -> this.state.speed.set(v.floatValue()));
        this.flightMaxHeight = new GuiTrackpadElement(mc, (v) -> this.state.flightMaxHeight.set(v));
        this.flightMinHeight = new GuiTrackpadElement(mc, (v) -> this.state.flightMinHeight.set(v));
        this.jumpPower = new GuiTrackpadElement(mc, (v) -> this.state.jumpPower.set(v.floatValue()));
        this.steeringOffset = new GuiBlockPosList(mc);

        GuiLabel steeringOffsetLabel = this.settingLabel("mappet.gui.npcs.movement.steering_offset").background();
        GuiIconElement addSteeringOffset = new GuiIconElement(mc, Icons.ADD, (b) -> this.steeringOffset.addBlockPos());

        addSteeringOffset.flex().relative(steeringOffsetLabel).xy(1F, 0.5F).w(10).anchor(1F, 0.5F);
        steeringOffsetLabel.add(addSteeringOffset);

        this.hasPost = this.settingToggle("mappet.gui.npcs.movement.post", (b) -> this.state.hasPost.set(b.isToggled()));
        this.postPosition = new GuiBlockPosElement(mc, (pos) -> this.state.postPosition = pos);
        this.postPosition.tooltip(IKey.lang("mappet.gui.npcs.movement.post_coordinates.tooltip"));
        this.postRadius = new GuiTrackpadElement(mc, (v) -> this.state.postRadius.set(v.floatValue()));
        this.postRadius.tooltip(IKey.lang("mappet.gui.npcs.movement.post_radius.tooltip"));
        this.patrolCirculate = this.settingToggle("mappet.gui.npcs.movement.patrol_circulate", (b) -> this.state.patrolCirculate.set(b.isToggled()));
        this.patrol = new GuiBlockPosAndTriggerList(mc);
        this.follow = new GuiTextElement(mc, 1000, (t) -> this.state.follow.set(t));

        GuiLabel patrolLabel = this.settingLabel("mappet.gui.npcs.movement.patrol_points").background();
        GuiIconElement addPatrol = new GuiIconElement(mc, Icons.ADD, (b) -> this.patrol.addBlockPos());
        addPatrol.flex().relative(patrolLabel).xy(1F, 0.5F).w(10).anchor(1F, 0.5F);
        patrolLabel.add(addPatrol);

        this.add(Elements.row(mc, 5,
            this.labeledNumber("mappet.gui.npcs.movement.speed", this.speed),
            this.labeledNumber("mappet.gui.npcs.movement.jump_power", this.jumpPower)));
        this.add(Elements.row(mc, 5,
            this.labeledNumber("mappet.gui.npcs.movement.flight_min_height", this.flightMinHeight),
            this.labeledNumber("mappet.gui.npcs.movement.flight_max_height", this.flightMaxHeight)));
        this.add(Elements.row(mc, 5,
            this.labeledNumber("mappet.gui.npcs.meta.path_distance", this.pathDistance),
            this.labeledNumber("mappet.gui.npcs.damage.fallback", this.fallback)));
        this.add(this.hasPost.marginTop(BLOCK_GAP), this.postPosition, this.postRadius);
        this.add(this.settingLabel("mappet.gui.npcs.movement.follow").marginTop(BLOCK_GAP), this.follow);

        GuiElement patrolArea = new GuiElement(mc);
        patrolArea.add(patrolLabel, this.patrol, this.patrolCirculate);
        patrolArea.flex().column(ROW_GAP).vertical().stretch();
        this.add(patrolArea.marginTop(BLOCK_GAP));

        GuiElement steeringOffsetArea = new GuiElement(mc);
        steeringOffsetArea.add(steeringOffsetLabel, this.steeringOffset);
        steeringOffsetArea.flex().column(ROW_GAP).vertical().stretch();
        this.add(steeringOffsetArea.marginTop(BLOCK_GAP));
    }

    @Override
    public void set(NpcState state)
    {
        super.set(state);

        this.pathDistance.setValue(state.pathDistance.get());
        this.fallback.setValue(state.fallback.get());
        this.speed.setValue(state.speed.get());
        this.flightMaxHeight.setValue(state.flightMaxHeight.get());
        this.flightMinHeight.setValue(state.flightMinHeight.get());
        this.jumpPower.setValue(state.jumpPower.get());
        this.steeringOffset.set(state.steeringOffset);
        this.hasPost.toggled(state.hasPost.get());
        this.postPosition.set(state.postPosition);
        this.postRadius.setValue(state.postRadius.get());
        this.patrolCirculate.toggled(state.patrolCirculate.get());
        this.patrol.set(state.patrol, state.patrolTriggers);
        this.follow.setText(state.follow.get());
    }
}
