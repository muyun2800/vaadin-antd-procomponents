import { create } from "zustand";

const useThemeStore = create(set => ({
    theme: undefined,
    setTheme: (newTheme) => set(state => ({ theme: newTheme })),
}));



export { useThemeStore }