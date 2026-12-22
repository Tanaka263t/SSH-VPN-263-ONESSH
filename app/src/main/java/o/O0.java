package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends View {
    public final long[] a;
    public int b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Path f;
    public final Path g;
    public final float h;

    public O0(Context context, int i) {
        super(context);
        this.a = new long[90];
        this.b = 0;
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.d = paint2;
        Paint paint3 = new Paint();
        this.e = paint3;
        this.f = new Path();
        this.g = new Path();
        float f = context.getResources().getDisplayMetrics().density;
        this.h = f;
        paint.setColor(0x26FFFFFF);
        paint.setStrokeWidth(Math.max(1.0f, f * 0.75f));
        paint2.setColor(i);
        paint2.setStrokeWidth(f * 2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setShadowLayer(f * 4.0f, 0.0f, 0.0f, i);
        paint3.setColor((i & 16777215) | 855638016);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setAntiAlias(true);
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float width = getWidth();
        float height = getHeight();
        int i = 0;
        while (true) {
            paint = this.c;
            if (i > 4) {
                break;
            }
            float f = (i * height) / 4.0f;
            canvas.drawLine(0.0f, f, width, f, paint);
            i++;
        }
        for (int i2 = 0; i2 <= 8; i2++) {
            float f2 = (i2 * width) / 8.0f;
            canvas.drawLine(f2, 0.0f, f2, height, paint);
        }
        long[] jArr = this.a;
        long jMax = 1024;
        for (long j : jArr) {
            jMax = Math.max(jMax, j);
        }
        Path path = this.f;
        path.reset();
        Path path2 = this.g;
        path2.reset();
        path2.moveTo(0.0f, height);
        for (int i3 = 0; i3 < 90; i3++) {
            long j2 = jArr[(this.b + i3) % 90];
            float f3 = (i3 * width) / 89.0f;
            float f4 = this.h;
            float f5 = (height - (((height - (3.0f * f4)) * j2) / jMax)) - f4;
            if (i3 == 0) {
                path.moveTo(f3, f5);
            } else {
                path.lineTo(f3, f5);
            }
            path2.lineTo(f3, f5);
        }
        path2.lineTo(width, height);
        path2.close();
        int color = this.d.getColor();
        this.e.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, height,
                (0x55 << 24) | (color & 16777215), color & 16777215, Shader.TileMode.CLAMP));
        canvas.drawPath(path2, this.e);
        canvas.drawPath(path, this.d);
    }
}
