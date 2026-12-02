/*
 This file is part of the Yildiz-Engine project, licenced under the MIT License  (MIT)
 Copyright (c) 2023 Grégory Van den Borre
 More infos available: https://engine.yildiz-games.be
 Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated
 documentation files (the "Software"), to deal in the Software without restriction, including without limitation
 the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to
 permit persons to whom the Software is furnished to do so, subject to the following conditions: The above copyright
 notice and this permission notice shall be included in all copies or substantial portions of the  Software.
 THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE
 WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS
 OR COPYRIGHT  HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR
 OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package be.yildizgames.module.window.widget.experimental;

import be.yildizgames.common.input.KeyboardInput;
import be.yildizgames.module.window.widget.keyboard.KeyboardLayout;

import java.util.Arrays;
import java.util.List;

/**
 * @author Grégory Van den Borre
 */
abstract class BaseKeyboardLayout implements KeyboardLayout {

    protected static final KeyboardLayoutKey Q = new KeyboardLayoutKey("q", "Q", KeyboardInput.Q);
    protected static final KeyboardLayoutKey W = new KeyboardLayoutKey("w", "W", KeyboardInput.W);
    protected static final KeyboardLayoutKey E = new KeyboardLayoutKey("e", "E", KeyboardInput.E);
    protected static final KeyboardLayoutKey R = new KeyboardLayoutKey("r", "R", KeyboardInput.R);
    protected static final KeyboardLayoutKey T = new KeyboardLayoutKey("t", "T", KeyboardInput.T);
    protected static final KeyboardLayoutKey Y = new KeyboardLayoutKey("y", "Y", KeyboardInput.Y);
    protected static final KeyboardLayoutKey U = new KeyboardLayoutKey("u", "U", KeyboardInput.U);
    protected static final KeyboardLayoutKey I = new KeyboardLayoutKey("i", "I", KeyboardInput.I);
    protected static final KeyboardLayoutKey O = new KeyboardLayoutKey("o", "O", KeyboardInput.O);
    protected static final KeyboardLayoutKey P = new KeyboardLayoutKey("p", "P", KeyboardInput.P);
    protected static final KeyboardLayoutKey A = new KeyboardLayoutKey("a", "A", KeyboardInput.A);
    protected static final KeyboardLayoutKey S = new KeyboardLayoutKey("s", "S", KeyboardInput.S);
    protected static final KeyboardLayoutKey D = new KeyboardLayoutKey("d", "D", KeyboardInput.D);
    protected static final KeyboardLayoutKey F = new KeyboardLayoutKey("f", "F", KeyboardInput.F);
    protected static final KeyboardLayoutKey G = new KeyboardLayoutKey("g", "G", KeyboardInput.G);
    protected static final KeyboardLayoutKey H = new KeyboardLayoutKey("h", "H", KeyboardInput.H);
    protected static final KeyboardLayoutKey J = new KeyboardLayoutKey("j", "J", KeyboardInput.J);
    protected static final KeyboardLayoutKey K = new KeyboardLayoutKey("k", "K", KeyboardInput.K);
    protected static final KeyboardLayoutKey L = new KeyboardLayoutKey("l", "L", KeyboardInput.L);
    protected static final KeyboardLayoutKey Z = new KeyboardLayoutKey("z", "Z", KeyboardInput.Z);
    protected static final KeyboardLayoutKey X = new KeyboardLayoutKey("x", "X", KeyboardInput.X);
    protected static final KeyboardLayoutKey C = new KeyboardLayoutKey("c", "C", KeyboardInput.C);
    protected static final KeyboardLayoutKey V = new KeyboardLayoutKey("v", "V", KeyboardInput.V);
    protected static final KeyboardLayoutKey B = new KeyboardLayoutKey("b", "B", KeyboardInput.B);
    protected static final KeyboardLayoutKey N = new KeyboardLayoutKey("n", "N", KeyboardInput.N);
    protected static final KeyboardLayoutKey M = new KeyboardLayoutKey("m", "M", KeyboardInput.M);
    protected static final KeyboardLayoutKey SPACE = new KeyboardLayoutKey(" ", " ", KeyboardInput.SPACE);

    private final KeyboardLayoutKey[][] keys;

    protected BaseKeyboardLayout(KeyboardLayoutKey[][] keys) {
        super();
        this.keys = keys;
    }

    @Override
    public final int getNumberOfRows() {
        return this.keys.length;
    }

    @Override
    public final int getNumberOfKeyForRow(int row) {
        return this.keys[row].length;
    }

    @Override
    public final KeyboardLayoutKey getKey(int column, int key) {
        return this.keys[column][key];
    }

    @Override
    public final List<KeyboardLayoutKey> getKeys() {
        return Arrays.stream(this.keys).flatMap(Arrays::stream).toList();
    }
}
