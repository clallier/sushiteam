package game.message;

import engine.message.IMessageType;

public enum SushiMessageType implements IMessageType {
    LockRotation,
    Pheromone, 
    Interact,
    DestroyWall,
    Damage, RallyPoint, Score, switchAnim, speedStim, GameScore, WeaponSpecial, MobCollide, Waypoint, killCount
}
