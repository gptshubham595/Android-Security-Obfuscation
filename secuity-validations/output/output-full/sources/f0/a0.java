package f0;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public int f1140a = 3;

    /* renamed from: b, reason: collision with root package name */
    public Object f1141b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1142c;

    public a0(Paint paint) {
        this.f1141b = paint;
    }

    public void a(int i4, int i5, int i6, int i7, int i8, int i9, boolean z4, boolean z5) {
        long[] jArr = (long[]) this.f1141b;
        int i10 = this.f1140a;
        int i11 = i10 + 3;
        this.f1140a = i11;
        int length = jArr.length;
        if (length <= i11) {
            int iMax = Math.max(length * 2, i11);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            p3.g.d(jArrCopyOf, "copyOf(...)");
            this.f1141b = jArrCopyOf;
            long[] jArrCopyOf2 = Arrays.copyOf((long[]) this.f1142c, iMax);
            p3.g.d(jArrCopyOf2, "copyOf(...)");
            this.f1142c = jArrCopyOf2;
        }
        long[] jArr2 = (long[]) this.f1141b;
        jArr2[i10] = (i5 << 32) | (i6 & 4294967295L);
        jArr2[i10 + 1] = (i7 << 32) | (i8 & 4294967295L);
        int i12 = i9 & 67108863;
        jArr2[i10 + 2] = ((z5 ? 1L : 0L) << 63) | ((z4 ? 1L : 0L) << 62) | (1 << 61) | (0 << 52) | (i12 << 26) | (i4 & 67108863);
        if (i9 < 0) {
            return;
        }
        for (int i13 = i10 - 3; i13 >= 0; i13 -= 3) {
            int i14 = i13 + 2;
            long j4 = jArr2[i14];
            if ((((int) j4) & 67108863) == i12) {
                jArr2[i14] = (j4 & (-2301339409586323457L)) | (((i10 - i13) & 511) << 52);
                return;
            }
        }
    }

    public void b(int i4) {
        if (this.f1140a == i4) {
            return;
        }
        this.f1140a = i4;
        Paint paint = (Paint) this.f1141b;
        if (Build.VERSION.SDK_INT >= 29) {
            paint.setBlendMode(n0.v.m(i4));
        } else {
            paint.setXfermode(new PorterDuffXfermode(n0.v.p(i4)));
        }
    }

    public void c(n0.v vVar) {
        ((Paint) this.f1141b).setColorFilter(null);
    }

    public void d(int i4) {
        ((Paint) this.f1141b).setStyle(i4 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public void e(int i4, o3.g gVar) {
        int i5 = i4 & 67108863;
        long[] jArr = (long[]) this.f1141b;
        int i6 = this.f1140a;
        for (int i7 = 0; i7 < jArr.length - 2 && i7 < i6; i7 += 3) {
            if ((((int) jArr[i7 + 2]) & 67108863) == i5) {
                long j4 = jArr[i7];
                long j5 = jArr[i7 + 1];
                gVar.d(Integer.valueOf((int) (j4 >> 32)), Integer.valueOf((int) j4), Integer.valueOf((int) (j5 >> 32)), Integer.valueOf((int) j5));
                return;
            }
        }
    }
}
