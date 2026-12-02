package be.yildizgames.module.window.widget.experimental;

import be.yildizgames.common.input.KeyboardInput;

/**
 * @author Grégory Van den Borre
 */
abstract class BaseEmailKeyboardLayout extends BaseSimpleKeyboardLayout {

    //#%'^_`{|}~
    protected static final KeyboardLayoutKey PERIOD = new KeyboardLayoutKey(".", ".", KeyboardInput.PERIOD);
    protected static final KeyboardLayoutKey AT = new KeyboardLayoutKey("@", "@", KeyboardInput.AT);
    protected static final KeyboardLayoutKey EXCLAMATION = new KeyboardLayoutKey("!", "!", KeyboardInput.EXCLAMATION);
    protected static final KeyboardLayoutKey INTERROGATION = new KeyboardLayoutKey("?", "?", KeyboardInput.INTERROGATION); //
    protected static final KeyboardLayoutKey EQUALS = new KeyboardLayoutKey("=", "=", KeyboardInput.EQUALS);
    protected static final KeyboardLayoutKey PLUS = new KeyboardLayoutKey("+", "+", KeyboardInput.PLUS);
    protected static final KeyboardLayoutKey MINUS = new KeyboardLayoutKey("-", "-", KeyboardInput.MINUS);
    protected static final KeyboardLayoutKey STAR = new KeyboardLayoutKey("*", "*", KeyboardInput.STAR);
    protected static final KeyboardLayoutKey AMP = new KeyboardLayoutKey("&", "&", KeyboardInput.AMPERSAND);
    protected static final KeyboardLayoutKey SLASH = new KeyboardLayoutKey("/", "/", KeyboardInput.SLASH);
    protected static final KeyboardLayoutKey DOLLAR = new KeyboardLayoutKey("$", "$", KeyboardInput.DOLLAR);

    protected BaseEmailKeyboardLayout(KeyboardLayoutKey[][] keys) {
        super(keys);
    }
}
