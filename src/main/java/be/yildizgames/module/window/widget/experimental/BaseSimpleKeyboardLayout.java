package be.yildizgames.module.window.widget.experimental;

import be.yildizgames.common.input.KeyboardInput;

/**
 * @author Grégory Van den Borre
 */
abstract class BaseSimpleKeyboardLayout extends BaseKeyboardLayout {

    protected static final KeyboardLayoutKey _1 = new KeyboardLayoutKey("1", "1", KeyboardInput.DIGIT1);
    protected static final KeyboardLayoutKey _2 = new KeyboardLayoutKey("2", "2", KeyboardInput.DIGIT2);
    protected static final KeyboardLayoutKey _3 = new KeyboardLayoutKey("3", "3", KeyboardInput.DIGIT3);
    protected static final KeyboardLayoutKey _4 = new KeyboardLayoutKey("4", "4", KeyboardInput.DIGIT4);
    protected static final KeyboardLayoutKey _5 = new KeyboardLayoutKey("5", "5", KeyboardInput.DIGIT5);
    protected static final KeyboardLayoutKey _6 = new KeyboardLayoutKey("6", "6", KeyboardInput.DIGIT6);
    protected static final KeyboardLayoutKey _7 = new KeyboardLayoutKey("7", "7", KeyboardInput.DIGIT7);
    protected static final KeyboardLayoutKey _8 = new KeyboardLayoutKey("8", "8", KeyboardInput.DIGIT8);
    protected static final KeyboardLayoutKey _9 = new KeyboardLayoutKey("9", "9", KeyboardInput.DIGIT9);
    protected static final KeyboardLayoutKey _0 = new KeyboardLayoutKey("0", "0", KeyboardInput.DIGIT0);

    protected BaseSimpleKeyboardLayout(KeyboardLayoutKey[][] keys) {
        super(keys);
    }
}
