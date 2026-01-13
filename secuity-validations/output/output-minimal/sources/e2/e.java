package e2;

import android.graphics.Insets;
import android.graphics.Rect;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f1916e = new e(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f1917a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1918b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1919c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1920d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a {
        static Insets a(int i5, int i6, int i7, int i8) {
            return Insets.of(i5, i6, i7, i8);
        }
    }

    private e(int i5, int i6, int i7, int i8) {
        this.f1917a = i5;
        this.f1918b = i6;
        this.f1919c = i7;
        this.f1920d = i8;
    }

    public static e a(e eVar, e eVar2) {
        return c(Math.max(eVar.f1917a, eVar2.f1917a), Math.max(eVar.f1918b, eVar2.f1918b), Math.max(eVar.f1919c, eVar2.f1919c), Math.max(eVar.f1920d, eVar2.f1920d));
    }

    public static e b(e eVar, e eVar2) {
        return c(Math.min(eVar.f1917a, eVar2.f1917a), Math.min(eVar.f1918b, eVar2.f1918b), Math.min(eVar.f1919c, eVar2.f1919c), Math.min(eVar.f1920d, eVar2.f1920d));
    }

    public static e c(int i5, int i6, int i7, int i8) {
        return (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) ? f1916e : new e(i5, i6, i7, i8);
    }

    public static e d(Rect rect) {
        return c(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static e e(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1920d == eVar.f1920d && this.f1917a == eVar.f1917a && this.f1919c == eVar.f1919c && this.f1918b == eVar.f1918b;
    }

    public Insets f() {
        return a.a(this.f1917a, this.f1918b, this.f1919c, this.f1920d);
    }

    public int hashCode() {
        return (((((this.f1917a * 31) + this.f1918b) * 31) + this.f1919c) * 31) + this.f1920d;
    }

    public String toString() {
        return "Insets{left=" + this.f1917a + ", top=" + this.f1918b + ", right=" + this.f1919c + ", bottom=" + this.f1920d + '}';
    }
}
