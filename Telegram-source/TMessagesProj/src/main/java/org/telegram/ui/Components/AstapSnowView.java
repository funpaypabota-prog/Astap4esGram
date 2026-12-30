
package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

import java.util.Random;

public class AstapSnowView extends View {

    private static class Snowflake {
        float x, y, speed, size, drift;
    }

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Snowflake[] flakes = new Snowflake[45];
    private final Random random = new Random();

    private boolean snowEnabled = true;
    private long lastTime = 0;

    public AstapSnowView(Context context) {
        super(context);

        paint.setColor(0xFFFFFFFF);
        paint.setStyle(Paint.Style.FILL);

        for (int i = 0; i < flakes.length; i++) {
            flakes[i] = new Snowflake();
            flakes[i].x = random.nextFloat() * 1000;
            flakes[i].y = random.nextFloat() * 1500;
            flakes[i].speed = 35 + random.nextFloat() * 65;
            flakes[i].size = 1.5f + random.nextFloat() * 2.5f;
            flakes[i].drift = -12 + random.nextFloat() * 24;
        }

        setClickable(false);
    }

    public void setSnowEnabled(boolean enabled) {
        snowEnabled = enabled;
        lastTime = 0;
        setVisibility(enabled ? VISIBLE : GONE);

        if (enabled) {
            invalidate();
        }
    }

    public boolean isSnowEnabled() {
        return snowEnabled;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (!snowEnabled) {
            return;
        }

        long now = System.currentTimeMillis();
        float delta = lastTime == 0 ? 0 : Math.min((now - lastTime) / 1000f, 0.05f);
        lastTime = now;

        float width = getWidth();
        float height = getHeight();

        for (Snowflake flake : flakes) {
            flake.y += flake.speed * delta;
            flake.x += flake.drift * delta;

            if (flake.y > height) {
                flake.y = -5;
                flake.x = random.nextFloat() * width;
            }

            if (flake.x < 0) flake.x = width;
            if (flake.x > width) flake.x = 0;

            canvas.drawCircle(
                    flake.x,
                    flake.y,
                    flake.size,
                    paint
            );
        }

        postInvalidateOnAnimation();
    }
}
