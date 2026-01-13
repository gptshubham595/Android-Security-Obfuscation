package d3;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f1052d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1053e;

    public h(Object obj, Object obj2) {
        this.f1052d = obj;
        this.f1053e = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return p3.g.a(this.f1052d, hVar.f1052d) && p3.g.a(this.f1053e, hVar.f1053e);
    }

    public final int hashCode() {
        Object obj = this.f1052d;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f1053e;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f1052d + ", " + this.f1053e + ')';
    }
}
