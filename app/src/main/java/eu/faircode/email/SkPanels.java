package eu.faircode.email;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import java.io.IOException;

// shiroikuma fork: the shapes of the Custom theme that the platform reads
// from the theme itself - the dialog panel, the menu panel, the fallback
// button frame. From Android 11 on, drawable-v30 names these classes, so the
// XML holds no colour and each shape is drawn in code from its roles, which
// the loader of SkPalette has laid over the resources by then. Below that the
// XML shapes of the same name are used.
@Keep
public final class SkPanels {
    private SkPanels() {
    }

    private static void setup(GradientDrawable d, Resources r, Resources.Theme theme,
                              int ground, int frame, float frameDp, float radiusDp) {
        float density = r.getDisplayMetrics().density;
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(r.getColor(ground, theme));
        d.setStroke(Math.max(1, Math.round(frameDp * density)), r.getColor(frame, theme));
        d.setCornerRadius(radiusDp * density);
    }

    @Keep
    public static class Dialog extends GradientDrawable {
        public Dialog() {
        }

        @Override
        public void inflate(@NonNull Resources r, @NonNull XmlPullParser parser,
                            @NonNull AttributeSet attrs, @Nullable Resources.Theme theme)
                throws XmlPullParserException, IOException {
            // Tells the shape the density it is made at. Without it a copy made
            // from the cache takes the measures below for 160 dpi and scales
            // them up once more, which drew every frame about three times as thick.
            super.inflate(r, parser, attrs, theme);
            setup(this, r, theme, R.color.customColorDialogGround, R.color.customColorDialogFrame, 2, 8);
        }
    }

    @Keep
    public static class Popup extends GradientDrawable {
        public Popup() {
        }

        @Override
        public void inflate(@NonNull Resources r, @NonNull XmlPullParser parser,
                            @NonNull AttributeSet attrs, @Nullable Resources.Theme theme)
                throws XmlPullParserException, IOException {
            // Tells the shape the density it is made at. Without it a copy made
            // from the cache takes the measures below for 160 dpi and scales
            // them up once more, which drew every frame about three times as thick.
            super.inflate(r, parser, attrs, theme);
            setup(this, r, theme, R.color.customColorMenuGround, R.color.customColorMenuFrame, 2, 6);
            // Keeps the first and the last row clear of the frame
            int pad = Math.round(4 * r.getDisplayMetrics().density);
            setPadding(0, pad, 0, pad);
        }
    }

    @Keep
    public static class Button extends GradientDrawable {
        public Button() {
        }

        @Override
        public void inflate(@NonNull Resources r, @NonNull XmlPullParser parser,
                            @NonNull AttributeSet attrs, @Nullable Resources.Theme theme)
                throws XmlPullParserException, IOException {
            // Tells the shape the density it is made at. Without it a copy made
            // from the cache takes the measures below for 160 dpi and scales
            // them up once more, which drew every frame about three times as thick.
            super.inflate(r, parser, attrs, theme);
            setup(this, r, theme, R.color.customColorButtonGround, R.color.customColorButtonFrame, 1.25f, 100);
        }
    }
}
