package c2;

import android.graphics.Insets;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f972e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f973a;

    /* renamed from: b, reason: collision with root package name */
    public final int f974b;

    /* renamed from: c, reason: collision with root package name */
    public final int f975c;

    /* renamed from: d, reason: collision with root package name */
    public final int f976d;

    public b(int i4, int i5, int i6, int i7) {
        this.f973a = i4;
        this.f974b = i5;
        this.f975c = i6;
        this.f976d = i7;
    }

    public static b a(b bVar, b bVar2) {
        return c(Math.max(bVar.f973a, bVar2.f973a), Math.max(bVar.f974b, bVar2.f974b), Math.max(bVar.f975c, bVar2.f975c), Math.max(bVar.f976d, bVar2.f976d));
    }

    public static b b(b bVar, b bVar2) {
        return c(Math.min(bVar.f973a, bVar2.f973a), Math.min(bVar.f974b, bVar2.f974b), Math.min(bVar.f975c, bVar2.f975c), Math.min(bVar.f976d, bVar2.f976d));
    }

    public static b c(int i4, int i5, int i6, int i7) {
        return (i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f972e : new b(i4, i5, i6, i7);
    }

    public static b d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return a.h(this.f973a, this.f974b, this.f975c, this.f976d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f976d == bVar.f976d && this.f973a == bVar.f973a && this.f975c == bVar.f975c && this.f974b == bVar.f974b;
    }

    public final int hashCode() {
        return (((((this.f973a * 31) + this.f974b) * 31) + this.f975c) * 31) + this.f976d;
    }

    public final String toString() {
        return "Insets{left=" + this.f973a + ", top=" + this.f974b + ", right=" + this.f975c + ", bottom=" + this.f976d + '}';
    }
}
