package v1;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final l f3542b = new l(0);

    /* renamed from: c, reason: collision with root package name */
    public static final l f3543c = new l(1);

    /* renamed from: a, reason: collision with root package name */
    public final int f3544a;

    public l(int i4) {
        this.f3544a = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return this.f3544a == ((l) obj).f3544a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3544a;
    }

    public final String toString() {
        int i4 = this.f3544a;
        if (i4 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i4 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i4 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + y1.a.a(arrayList, ", ", null, 62) + ']';
    }
}
