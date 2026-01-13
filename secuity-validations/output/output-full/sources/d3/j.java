package d3;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Throwable f1054d;

    public j(Throwable th) {
        p3.g.e(th, "exception");
        this.f1054d = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return p3.g.a(this.f1054d, ((j) obj).f1054d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1054d.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f1054d + ')';
    }
}
