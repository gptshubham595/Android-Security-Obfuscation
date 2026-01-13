package androidx.lifecycle;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f173a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f174b;

    public c(int i4, Method method) throws SecurityException {
        this.f173a = i4;
        this.f174b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f173a == cVar.f173a && this.f174b.getName().equals(cVar.f174b.getName());
    }

    public final int hashCode() {
        return this.f174b.getName().hashCode() + (this.f173a * 31);
    }
}
