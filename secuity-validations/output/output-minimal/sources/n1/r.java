package n1;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class r {
    public static final int b(List list, int i5) {
        int i6;
        int iB = ((u) j3.q.P(list)).b();
        boolean z4 = false;
        if (!(i5 <= ((u) j3.q.P(list)).b())) {
            s1.a.a("Index " + i5 + " should be less or equal than last line's end " + iB);
        }
        int size = list.size() - 1;
        int i7 = 0;
        while (true) {
            if (i7 > size) {
                i6 = -(i7 + 1);
                break;
            }
            i6 = (i7 + size) >>> 1;
            u uVar = (u) list.get(i6);
            char c5 = uVar.f() > i5 ? (char) 1 : uVar.b() <= i5 ? (char) 65535 : (char) 0;
            if (c5 >= 0) {
                if (c5 <= 0) {
                    break;
                }
                size = i6 - 1;
            } else {
                i7 = i6 + 1;
            }
        }
        if (i6 >= 0 && i6 < list.size()) {
            z4 = true;
        }
        if (!z4) {
            s1.a.a("Found paragraph index " + i6 + " should be in range [0, " + list.size() + ").\nDebug info: index=" + i5 + ", paragraphs=[" + a2.a.d(list, null, null, null, 0, null, new u3.l() { // from class: n1.q
                @Override // u3.l
                public final Object i(Object obj) {
                    return r.c((u) obj);
                }
            }, 31, null) + ']');
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(u uVar) {
        return '[' + uVar.f() + ", " + uVar.b() + ')';
    }

    public static final int d(List list, int i5) {
        int size = list.size() - 1;
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) >>> 1;
            u uVar = (u) list.get(i7);
            char c5 = uVar.g() > i5 ? (char) 1 : uVar.c() <= i5 ? (char) 65535 : (char) 0;
            if (c5 < 0) {
                i6 = i7 + 1;
            } else {
                if (c5 <= 0) {
                    return i7;
                }
                size = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static final int e(List list, float f5) {
        if (f5 <= 0.0f) {
            return 0;
        }
        if (f5 >= ((u) j3.q.P(list)).a()) {
            return j3.q.m(list);
        }
        int size = list.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            u uVar = (u) list.get(i6);
            char c5 = uVar.h() > f5 ? (char) 1 : uVar.a() <= f5 ? (char) 65535 : (char) 0;
            if (c5 < 0) {
                i5 = i6 + 1;
            } else {
                if (c5 <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static final void f(List list, long j5, u3.l lVar) {
        int size = list.size();
        for (int iB = b(list, m2.j(j5)); iB < size; iB++) {
            u uVar = (u) list.get(iB);
            if (uVar.f() >= m2.i(j5)) {
                return;
            }
            if (uVar.f() != uVar.b()) {
                lVar.i(uVar);
            }
        }
    }
}
