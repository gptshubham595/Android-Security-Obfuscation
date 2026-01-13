package v2;

import android.os.Bundle;
import androidx.lifecycle.k0;
import androidx.lifecycle.o;
import androidx.lifecycle.q0;
import androidx.lifecycle.s;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import b1.d1;
import com.example.sample.MainActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3559d;

    /* renamed from: e, reason: collision with root package name */
    public final MainActivity f3560e;

    public /* synthetic */ b(MainActivity mainActivity, int i4) {
        this.f3559d = i4;
        this.f3560e = mainActivity;
    }

    @Override // androidx.lifecycle.s
    public final void b(u uVar, o oVar) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        switch (this.f3559d) {
            case 0:
                MainActivity mainActivity = this.f3560e;
                d1 d1Var = mainActivity.f269g;
                if (oVar != o.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                uVar.a().f(this);
                Bundle bundleH = ((d1) d1Var.f335f).h("androidx.savedstate.Restarter");
                if (bundleH == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleH.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                int size = stringArrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    String str = stringArrayList.get(i4);
                    i4++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, b.class.getClassLoader()).asSubclass(c.class);
                        g.b(clsAsSubclass);
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                g.b(objNewInstance);
                                LinkedHashMap linkedHashMap = mainActivity.c().f229a;
                                d1 d1Var2 = (d1) d1Var.f335f;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    String str3 = (String) it.next();
                                    g.e(str3, "key");
                                    q0 q0Var = (q0) linkedHashMap.get(str3);
                                    if (q0Var != null) {
                                        k0.a(q0Var, d1Var2, mainActivity.f38d);
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    d1Var2.m();
                                }
                            } catch (Exception e4) {
                                throw new RuntimeException("Failed to instantiate " + str2, e4);
                            }
                        } catch (NoSuchMethodException e5) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e5);
                        }
                    } catch (ClassNotFoundException e6) {
                        throw new RuntimeException("Class " + str2 + " wasn't found", e6);
                    }
                }
                return;
            default:
                MainActivity mainActivity2 = this.f3560e;
                if (mainActivity2.f270h == null) {
                    b.g gVar = (b.g) mainActivity2.getLastNonConfigurationInstance();
                    if (gVar != null) {
                        mainActivity2.f270h = gVar.f256a;
                    }
                    if (mainActivity2.f270h == null) {
                        mainActivity2.f270h = new t0(0);
                    }
                }
                mainActivity2.f38d.f(this);
                return;
        }
    }
}
