package game.message;

import engine.message.IMessageType;

public enum SushiMessageType implements IMessageType {
    LockRotation,
    Pheromone, 
    Interact,
    DestroyWall,
    Damage, RallyPoint, Score, speedStim, GameScore, WeaponSpecial, MobCollide, killCount,
    StartOfLevel, EndOfLevel
}
