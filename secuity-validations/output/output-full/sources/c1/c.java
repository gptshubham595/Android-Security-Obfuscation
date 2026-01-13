package c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public String f671a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f672b = new int[2];

    public abstract int[] a(int i4);

    public final int[] b(int i4, int i5) {
        if (i4 < 0 || i5 < 0 || i4 == i5) {
            return null;
        }
        int[] iArr = this.f672b;
        iArr[0] = i4;
        iArr[1] = i5;
        return iArr;
    }

    public final String c() {
        String str = this.f671a;
        if (str != null) {
            return str;
        }
        p3.g.i("text");
        throw null;
    }

    public abstract int[] d(int i4);
}
