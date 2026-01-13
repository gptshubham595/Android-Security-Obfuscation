package g0;

import java.util.ArrayList;
import v.m0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1313a = new ArrayList();

    public i(Object obj) {
    }

    public final boolean a(m0 m0Var, Object obj) {
        ArrayList arrayList = m0Var.f3266a;
        if (arrayList == null) {
            return true;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj2 = arrayList.get(i4);
            if (obj2 instanceof v.a) {
                if (obj2.equals(obj)) {
                    return true;
                }
            } else {
                if (!(obj2 instanceof m0)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (a((m0) obj2, obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(m0 m0Var, Object obj) {
    }
}
