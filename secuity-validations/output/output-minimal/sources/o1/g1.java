package o1;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g1 extends Canvas {

    /* renamed from: a, reason: collision with root package name */
    private Canvas f3894a;

    public final void a(Canvas canvas) {
        this.f3894a = canvas;
    }

    @Override // android.graphics.Canvas
    public boolean clipOutPath(Path path) {
        m mVar = m.f3925a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return mVar.a(canvas, path);
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(RectF rectF) {
        m mVar = m.f3925a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return mVar.e(canvas, rectF);
    }

    @Override // android.graphics.Canvas
    public boolean clipPath(Path path, Region.Op op) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipPath(path, op);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(RectF rectF, Region.Op op) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(rectF, op);
    }

    @Override // android.graphics.Canvas
    public void concat(Matrix matrix) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.concat(matrix);
    }

    @Override // android.graphics.Canvas
    public void disableZ() {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.a(canvas);
    }

    @Override // android.graphics.Canvas
    public void drawARGB(int i5, int i6, int i7, int i8) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawARGB(i5, i6, i7, i8);
    }

    @Override // android.graphics.Canvas
    public void drawArc(RectF rectF, float f5, float f6, boolean z4, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawArc(rectF, f5, f6, z4, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(Bitmap bitmap, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(bitmap, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmapMesh(Bitmap bitmap, int i5, int i6, float[] fArr, int i7, int[] iArr, int i8, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmapMesh(bitmap, i5, i6, fArr, i7, iArr, i8, paint);
    }

    @Override // android.graphics.Canvas
    public void drawCircle(float f5, float f6, float f7, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawCircle(f5, f6, f7, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i5) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawColor(i5);
    }

    @Override // android.graphics.Canvas
    public void drawDoubleRoundRect(RectF rectF, float f5, float f6, RectF rectF2, float f7, float f8, Paint paint) {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.e(canvas, rectF, f5, f6, rectF2, f7, f8, paint);
    }

    @Override // android.graphics.Canvas
    public void drawGlyphs(int[] iArr, int i5, float[] fArr, int i6, int i7, Font font, Paint paint) {
        b0 b0Var = b0.f3841a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        b0Var.a(canvas, iArr, i5, fArr, i6, i7, font, paint);
    }

    @Override // android.graphics.Canvas
    public void drawLine(float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawLine(f5, f6, f7, f8, paint);
    }

    @Override // android.graphics.Canvas
    public void drawLines(float[] fArr, int i5, int i6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawLines(fArr, i5, i6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawOval(RectF rectF, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawOval(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPaint(Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPaint(paint);
    }

    @Override // android.graphics.Canvas
    public void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        b0 b0Var = b0.f3841a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        b0Var.b(canvas, ninePatch, rect, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPath(Path path, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(Picture picture) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPicture(picture);
    }

    @Override // android.graphics.Canvas
    public void drawPoint(float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPoint(f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPoints(float[] fArr, int i5, int i6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPoints(fArr, i5, i6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPosText(char[] cArr, int i5, int i6, float[] fArr, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPosText(cArr, i5, i6, fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRGB(int i5, int i6, int i7) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawRGB(i5, i6, i7);
    }

    @Override // android.graphics.Canvas
    public void drawRect(RectF rectF, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawRect(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRenderNode(RenderNode renderNode) {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.g(canvas, renderNode);
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(RectF rectF, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawRoundRect(rectF, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(char[] cArr, int i5, int i6, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawText(cArr, i5, i6, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(char[] cArr, int i5, int i6, Path path, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawTextOnPath(cArr, i5, i6, path, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(char[] cArr, int i5, int i6, int i7, int i8, float f5, float f6, boolean z4, Paint paint) {
        g gVar = g.f3884a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        gVar.b(canvas, cArr, i5, i6, i7, i8, f5, f6, z4, paint);
    }

    @Override // android.graphics.Canvas
    public void drawVertices(Canvas.VertexMode vertexMode, int i5, float[] fArr, int i6, float[] fArr2, int i7, int[] iArr, int i8, short[] sArr, int i9, int i10, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawVertices(vertexMode, i5, fArr, i6, fArr2, i7, iArr, i8, sArr, i9, i10, paint);
    }

    @Override // android.graphics.Canvas
    public void enableZ() {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.i(canvas);
    }

    @Override // android.graphics.Canvas
    public boolean getClipBounds(Rect rect) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        boolean clipBounds = canvas.getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public int getDensity() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.getDensity();
    }

    @Override // android.graphics.Canvas
    public DrawFilter getDrawFilter() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.getDrawFilter();
    }

    @Override // android.graphics.Canvas
    public int getHeight() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.getHeight();
    }

    @Override // android.graphics.Canvas
    public void getMatrix(Matrix matrix) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.getMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapHeight() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.getMaximumBitmapHeight();
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapWidth() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.getMaximumBitmapWidth();
    }

    @Override // android.graphics.Canvas
    public int getSaveCount() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.getSaveCount();
    }

    @Override // android.graphics.Canvas
    public int getWidth() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.getWidth();
    }

    @Override // android.graphics.Canvas
    public boolean isOpaque() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.isOpaque();
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.quickReject(rectF, edgeType);
    }

    @Override // android.graphics.Canvas
    public void restore() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.restore();
    }

    @Override // android.graphics.Canvas
    public void restoreToCount(int i5) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.restoreToCount(i5);
    }

    @Override // android.graphics.Canvas
    public void rotate(float f5) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.rotate(f5);
    }

    @Override // android.graphics.Canvas
    public int save() {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.save();
    }

    @Override // android.graphics.Canvas
    public int saveLayer(RectF rectF, Paint paint, int i5) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayer(rectF, paint, i5);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(RectF rectF, int i5, int i6) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayerAlpha(rectF, i5, i6);
    }

    @Override // android.graphics.Canvas
    public void scale(float f5, float f6) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.scale(f5, f6);
    }

    @Override // android.graphics.Canvas
    public void setBitmap(Bitmap bitmap) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.setBitmap(bitmap);
    }

    @Override // android.graphics.Canvas
    public void setDensity(int i5) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.setDensity(i5);
    }

    @Override // android.graphics.Canvas
    public void setDrawFilter(DrawFilter drawFilter) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.setDrawFilter(drawFilter);
    }

    @Override // android.graphics.Canvas
    public void setMatrix(Matrix matrix) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.setMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public void skew(float f5, float f6) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.skew(f5, f6);
    }

    @Override // android.graphics.Canvas
    public void translate(float f5, float f6) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.translate(f5, f6);
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(Rect rect) {
        m mVar = m.f3925a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return mVar.d(canvas, rect);
    }

    @Override // android.graphics.Canvas
    public boolean clipPath(Path path) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipPath(path);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(Rect rect, Region.Op op) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(rect, op);
    }

    @Override // android.graphics.Canvas
    public void drawArc(float f5, float f6, float f7, float f8, float f9, float f10, boolean z4, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawArc(f5, f6, f7, f8, f9, f10, z4, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(bitmap, rect, rectF, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(long j5) {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.c(canvas, j5);
    }

    @Override // android.graphics.Canvas
    public void drawLines(float[] fArr, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawLines(fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawOval(float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawOval(f5, f6, f7, f8, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        b0 b0Var = b0.f3841a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        b0Var.c(canvas, ninePatch, rectF, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(Picture picture, RectF rectF) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPicture(picture, rectF);
    }

    @Override // android.graphics.Canvas
    public void drawPoints(float[] fArr, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPoints(fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPosText(String str, float[] fArr, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPosText(str, fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRect(Rect rect, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawRect(rect, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(float f5, float f6, float f7, float f8, float f9, float f10, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawRoundRect(f5, f6, f7, f8, f9, f10, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(String str, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawText(str, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(String str, Path path, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawTextOnPath(str, path, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(RectF rectF) {
        x xVar = x.f3929a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return xVar.c(canvas, rectF);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(RectF rectF, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayer(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(RectF rectF, int i5) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayerAlpha(rectF, i5);
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(float f5, float f6, float f7, float f8) {
        m mVar = m.f3925a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return mVar.b(canvas, f5, f6, f7, f8);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(RectF rectF) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(rectF);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(bitmap, rect, rect2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i5, PorterDuff.Mode mode) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawColor(i5, mode);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(Picture picture, Rect rect) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawPicture(picture, rect);
    }

    @Override // android.graphics.Canvas
    public void drawRect(float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawRect(f5, f6, f7, f8, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(String str, int i5, int i6, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawText(str, i5, i6, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.quickReject(path, edgeType);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(float f5, float f6, float f7, float f8, Paint paint, int i5) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayer(f5, f6, f7, f8, paint, i5);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(float f5, float f6, float f7, float f8, int i5, int i6) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayerAlpha(f5, f6, f7, f8, i5, i6);
    }

    @Override // android.graphics.Canvas
    public boolean clipOutRect(int i5, int i6, int i7, int i8) {
        m mVar = m.f3925a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return mVar.c(canvas, i5, i6, i7, i8);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(Rect rect) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(rect);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(int[] iArr, int i5, int i6, float f5, float f6, int i7, int i8, boolean z4, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(iArr, i5, i6, f5, f6, i7, i8, z4, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i5, BlendMode blendMode) {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.b(canvas, i5, blendMode);
    }

    @Override // android.graphics.Canvas
    public void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.f(canvas, rectF, fArr, rectF2, fArr2, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(CharSequence charSequence, int i5, int i6, float f5, float f6, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawText(charSequence, i5, i6, f5, f6, paint);
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(CharSequence charSequence, int i5, int i6, int i7, int i8, float f5, float f6, boolean z4, Paint paint) {
        g gVar = g.f3884a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        gVar.a(canvas, charSequence, i5, i6, i7, i8, f5, f6, z4, paint);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(Path path) {
        x xVar = x.f3929a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return xVar.b(canvas, path);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(float f5, float f6, float f7, float f8, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayer(f5, f6, f7, f8, paint);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(float f5, float f6, float f7, float f8, int i5) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.saveLayerAlpha(f5, f6, f7, f8, i5);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(float f5, float f6, float f7, float f8, Region.Op op) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(f5, f6, f7, f8, op);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(int[] iArr, int i5, int i6, int i7, int i8, int i9, int i10, boolean z4, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(iArr, i5, i6, i7, i8, i9, i10, z4, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(long j5, BlendMode blendMode) {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.d(canvas, j5, blendMode);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(float f5, float f6, float f7, float f8, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.quickReject(f5, f6, f7, f8, edgeType);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(float f5, float f6, float f7, float f8) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(f5, f6, f7, f8);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        canvas.drawBitmap(bitmap, matrix, paint);
    }

    @Override // android.graphics.Canvas
    public boolean quickReject(float f5, float f6, float f7, float f8) {
        x xVar = x.f3929a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return xVar.a(canvas, f5, f6, f7, f8);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(int i5, int i6, int i7, int i8) {
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        return canvas.clipRect(i5, i6, i7, i8);
    }

    @Override // android.graphics.Canvas
    public void drawTextRun(MeasuredText measuredText, int i5, int i6, int i7, int i8, float f5, float f6, boolean z4, Paint paint) {
        t tVar = t.f3928a;
        Canvas canvas = this.f3894a;
        if (canvas == null) {
            v3.n.o("nativeCanvas");
            canvas = null;
        }
        tVar.h(canvas, measuredText, i5, i6, i7, i8, f5, f6, z4, paint);
    }
}
