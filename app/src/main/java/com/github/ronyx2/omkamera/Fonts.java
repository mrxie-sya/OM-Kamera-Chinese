package com.github.ronyx2.omkamera;

import android.content.Context;
import android.graphics.Typeface;

/**
 * 相机自带的系统字体没有中文字形，中文会显示成方框。这里随 APK 带一套思源黑体子集
 * （Noto Sans SC，OFL 许可），覆盖中英文和标点，启动时加载一次即可。
 */
public final class Fonts {
    private static Typeface normal;
    private static Typeface bold;
    private static boolean loaded;

    private Fonts() {
    }

    /** 必须在创建任何界面控件之前调用；重复调用无副作用。 */
    public static synchronized void init(Context context) {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            normal = Typeface.createFromAsset(context.getAssets(), "fonts/omk_cjk.ttf");
            bold = Typeface.createFromAsset(context.getAssets(), "fonts/omk_cjk_bold.ttf");
            Log.info("fonts: 内置中文字体已加载");
        } catch (Throwable t) {
            Log.error("fonts", t);
        }
        if (normal == null) {
            normal = Typeface.DEFAULT;
        }
        if (bold == null) {
            bold = Typeface.DEFAULT_BOLD;
        }
    }

    public static Typeface normal() {
        return normal != null ? normal : Typeface.DEFAULT;
    }

    public static Typeface bold() {
        return bold != null ? bold : Typeface.DEFAULT_BOLD;
    }
}
