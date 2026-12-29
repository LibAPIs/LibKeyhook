package com.mclarkdev.tools.libkeyhook;

import com.sun.jna.platform.win32.User32;

/**
 * LibKeyhook // LibKeyhookNativeListener
 * 
 * The NativeListener handles the native key press events from Windows.
 */
public interface LibKeyhookNativeListener {

	/**
	 * Receives a Windows {@code WM_KEYUP} event from the low-level keyboard hook.
	 *
	 * @param lParam native key release data, including the virtual key code
	 *               ({@code vkCode}), scan code, flags and event time
	 */
	public void onKeyUp(User32.KBDLLHOOKSTRUCT lParam);

	/**
	 * Receives a Windows {@code WM_KEYDOWN} event from the low-level keyboard hook.
	 *
	 * @param lParam native key press data, including the virtual key code
	 *               ({@code vkCode}), scan code, flags and event time
	 */
	public void onKeyDown(User32.KBDLLHOOKSTRUCT lParam);
}
