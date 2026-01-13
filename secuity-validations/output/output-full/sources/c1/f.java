package c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends c {

    /* renamed from: c, reason: collision with root package name */
    public static f f714c;

    @Override // c1.c
    public final int[] a(int i4) {
        int length = c().length();
        if (length <= 0 || i4 >= length) {
            return null;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        while (i4 < length && c().charAt(i4) == '\n' && (c().charAt(i4) == '\n' || (i4 != 0 && c().charAt(i4 - 1) != '\n'))) {
            i4++;
        }
        if (i4 >= length) {
            return null;
        }
        int i5 = i4 + 1;
        while (i5 < length && !e(i5)) {
            i5++;
        }
        return b(i4, i5);
    }

    @Override // c1.c
    public final int[] d(int i4) {
        int length = c().length();
        if (length <= 0 || i4 <= 0) {
            return null;
        }
        if (i4 > length) {
            i4 = length;
        }
        while (i4 > 0 && c().charAt(i4 - 1) == '\n' && !e(i4)) {
            i4--;
        }
        if (i4 <= 0) {
            return null;
        }
        int i5 = i4 - 1;
        while (i5 > 0 && (c().charAt(i5) == '\n' || (i5 != 0 && c().charAt(i5 - 1) != '\n'))) {
            i5--;
        }
        return b(i5, i4);
    }

    public final boolean e(int i4) {
        if (i4 <= 0 || c().charAt(i4 - 1) == '\n') {
            return false;
        }
        return i4 == c().length() || c().charAt(i4) == '\n';
    }
}
