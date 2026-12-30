package io.freemytv;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

/**
 * Clean ticker labels for P2 portfolio assets (VUAA, FIBRATC, SOXX, VT, QQQM, NAFTRAC)
 * replacing the stock cryptocurrency vector drawables.
 */
final class Glyphs {
    private Glyphs() {}

    private static final Paint PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);

    static {
        PAINT.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD));
        PAINT.setTextAlign(Paint.Align.CENTER);
    }

    /** Draws the ticker symbol centered at (cx, cy), sized relative to cap height `cap`, in `color`. */
    static void coin(Context context, Canvas c, String ticker, float cx, float cy, float cap, int color) {
        if (ticker == null || ticker.isEmpty()) return;
        PAINT.setColor(color);
        PAINT.setTextSize(Math.max(10f, cap * 0.92f));
        Paint.FontMetrics fm = PAINT.getFontMetrics();
        float base = cy - (fm.ascent + fm.descent) / 2f;
        c.drawText(ticker, cx, base, PAINT);
    }

    /** Width the ticker symbol takes up (for laying out inline quote rows). */
    static float width(Context context, String ticker, float cap) {
        if (ticker == null || ticker.isEmpty()) return 0f;
        PAINT.setTextSize(Math.max(10f, cap * 0.92f));
        return PAINT.measureText(ticker);
    }
}
