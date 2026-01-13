package p3;

import e3.v;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements t3.b, c {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f2519b;

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f2520c;

    /* renamed from: a, reason: collision with root package name */
    public final Class f2521a;

    static {
        Map mapSingletonMap;
        List listT = e3.n.T(o3.a.class, o3.c.class, o3.e.class, o3.f.class, o3.g.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, o3.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, d0.b.class, o3.d.class);
        ArrayList arrayList = new ArrayList(e3.o.V(listT));
        int i4 = 0;
        int i5 = 0;
        for (Object obj : listT) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                e3.n.U();
                throw null;
            }
            arrayList.add(new d3.h((Class) obj, Integer.valueOf(i5)));
            i5 = i6;
        }
        int size = arrayList.size();
        if (size == 0) {
            mapSingletonMap = v.f1131d;
        } else if (size != 1) {
            mapSingletonMap = new LinkedHashMap(a.a.y(arrayList.size()));
            int size2 = arrayList.size();
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                d3.h hVar = (d3.h) obj2;
                mapSingletonMap.put(hVar.f1052d, hVar.f1053e);
            }
        } else {
            d3.h hVar2 = (d3.h) arrayList.get(0);
            g.e(hVar2, "pair");
            mapSingletonMap = Collections.singletonMap(hVar2.f1052d, hVar2.f1053e);
            g.d(mapSingletonMap, "singletonMap(...)");
        }
        f2519b = mapSingletonMap;
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        g.d(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            g.b(str);
            sb.append(v3.g.I(str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f2519b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.a.y(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), v3.g.I((String) entry2.getValue()));
        }
        f2520c = linkedHashMap;
    }

    public d(Class cls) {
        this.f2521a = cls;
    }

    @Override // p3.c
    public final Class a() {
        return this.f2521a;
    }

    public final String b() {
        String str;
        Class cls = this.f2521a;
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = f2520c;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return v3.g.H(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return v3.g.H(simpleName, enclosingConstructor.getName() + '$');
        }
        int iC = v3.g.C(simpleName, '$', 0, 6);
        if (iC == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iC + 1, simpleName.length());
        g.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && a.a.t(this).equals(a.a.t((t3.b) obj));
    }

    public final int hashCode() {
        return a.a.t(this).hashCode();
    }

    public final String toString() {
        return this.f2521a.toString() + " (Kotlin reflection is not available)";
    }
}
