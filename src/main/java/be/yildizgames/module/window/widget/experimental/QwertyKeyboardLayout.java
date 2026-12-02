/*
 * This file is part of the Yildiz-Engine project, licenced under the MIT License  (MIT)
 *
 * Copyright (c) 2022 Grégory Van den Borre
 *
 * More infos available: https://engine.yildiz-games.be
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the
 * following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial
 * portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED
 * INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A
 * PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF
 * CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE
 * OR THE USE OR OTHER DEALINGS IN THE  SOFTWARE.
 */

package be.yildizgames.module.window.widget.experimental;


import be.yildizgames.common.input.KeyboardInput;

/**
 * @author Grégory Van den Borre
 */
class QwertyKeyboardLayout extends BaseKeyboardLayout {

    QwertyKeyboardLayout() {
        super(new KeyboardLayoutKey[][]{
                {
                        new KeyboardLayoutKey("`", "~", KeyboardInput.BACK_QUOTE),
                        new KeyboardLayoutKey("1", "!", KeyboardInput.DIGIT1),
                        new KeyboardLayoutKey("2", "@", KeyboardInput.DIGIT2),
                        new KeyboardLayoutKey("3", "#", KeyboardInput.DIGIT3),
                        new KeyboardLayoutKey("4", "$", KeyboardInput.DIGIT4),
                        new KeyboardLayoutKey("5", "%", KeyboardInput.DIGIT5),
                        new KeyboardLayoutKey("6", "^", KeyboardInput.DIGIT6),
                        new KeyboardLayoutKey("7", "&", KeyboardInput.DIGIT7),
                        new KeyboardLayoutKey("8", "*", KeyboardInput.DIGIT8),
                        new KeyboardLayoutKey("9", "(", KeyboardInput.DIGIT9),
                        new KeyboardLayoutKey("0", ")", KeyboardInput.DIGIT0),
                        new KeyboardLayoutKey("-", "_", KeyboardInput.SUBTRACT),
                        new KeyboardLayoutKey("=", "+", KeyboardInput.EQUALS)
                },
                {
                        Q, W, E, R, T, Y, U, I, O, P,
                        new KeyboardLayoutKey("[", "{", KeyboardInput.OPEN_BRACKET),
                        new KeyboardLayoutKey("]", "}", KeyboardInput.CLOSE_BRACKET),
                        new KeyboardLayoutKey("\\", "|", KeyboardInput.BACK_SLASH)
                },
                {
                        A, S, D, F, G, H, J, K, L,
                        new KeyboardLayoutKey(";", ":", KeyboardInput.SEMICOLON),
                        new KeyboardLayoutKey("'", "\"", KeyboardInput.QUOTE)
                },
                {
                        Z, X, C, V, B, N, M,
                        new KeyboardLayoutKey(",", "<", KeyboardInput.COMMA),
                        new KeyboardLayoutKey(".", ">", KeyboardInput.PERIOD),
                        new KeyboardLayoutKey("/", "?", KeyboardInput.SLASH)
                },
                {
                        SPACE
                }
        });
    }
}
